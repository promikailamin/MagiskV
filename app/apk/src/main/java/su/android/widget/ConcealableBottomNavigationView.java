package su.android.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.interpolator.view.animation.FastOutLinearInInterpolator;

import su.android.R;

public class ConcealableBottomNavigationView extends LinearLayout {

    public interface OnItemSelectedListener {
        boolean onMenuItemSelected(@NonNull MenuItem item);
    }

    private final MenuBuilder menu;
    private OnItemSelectedListener selectedListener;
    private OnItemSelectedListener reselectedListener;
    private boolean isHidden;

    public ConcealableBottomNavigationView(@NonNull Context context) {
        this(context, null);
    }

    public ConcealableBottomNavigationView(@NonNull Context context, @Nullable AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public ConcealableBottomNavigationView(@NonNull Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        setOrientation(HORIZONTAL);
        setGravity(Gravity.CENTER_VERTICAL);
        setBackgroundResource(R.drawable.bg_bottom_nav_miuix);
        setElevation(getResources().getDimension(R.dimen.miuix_elevation_floating));
        setClipToPadding(false);

        menu = new MenuBuilder(context);
        new MenuInflater(context).inflate(R.menu.menu_bottom_nav, menu);
        rebuild();
    }

    public Menu getMenu() {
        return menu;
    }

    public void setOnItemSelectedListener(OnItemSelectedListener listener) {
        selectedListener = listener;
    }

    public void setOnItemReselectedListener(OnItemSelectedListener listener) {
        reselectedListener = listener;
    }

    public void refresh() {
        rebuild();
    }

    private void rebuild() {
        removeAllViews();

        for (int i = 0; i < menu.size(); i++) {
            MenuItem item = menu.getItem(i);
            boolean checked = item.isChecked();
            boolean enabled = item.isEnabled();

            LinearLayout entry = new LinearLayout(getContext());
            entry.setOrientation(VERTICAL);
            entry.setGravity(Gravity.CENTER);
            entry.setClickable(true);
            entry.setFocusable(true);
            entry.setEnabled(enabled);
            entry.setAlpha(enabled ? 1f : 0.4f);

            int color = resolveColor(checked ? R.attr.colorSecondary : R.attr.colorOnSurfaceVariant);

            ImageView icon = new ImageView(getContext());
            Drawable drawable = item.getIcon();
            if (drawable != null) {
                drawable = drawable.mutate();
                drawable.setState(checked
                        ? new int[]{android.R.attr.state_checked}
                        : new int[]{});
            }
            icon.setImageDrawable(drawable);
            icon.setColorFilter(color);
            entry.addView(icon, new LayoutParams(dp(24), dp(24)));

            TextView title = new TextView(getContext());
            title.setText(item.getTitle());
            title.setTextSize(TypedValue.COMPLEX_UNIT_SP, 11);
            title.setTextColor(color);
            title.setGravity(Gravity.CENTER);
            entry.addView(title, new LayoutParams(LayoutParams.WRAP_CONTENT, LayoutParams.WRAP_CONTENT));

            final int index = i;
            entry.setOnClickListener(v -> {
                if (!item.isEnabled()) return;
                boolean wasChecked = item.isChecked();
                for (int j = 0; j < menu.size(); j++) {
                    menu.getItem(j).setChecked(j == index);
                }
                rebuild();
                OnItemSelectedListener listener = wasChecked ? reselectedListener : selectedListener;
                if (listener != null) listener.onMenuItemSelected(item);
            });

            addView(entry, new LayoutParams(0, LayoutParams.MATCH_PARENT, 1f));
        }
    }

    private int resolveColor(int attr) {
        TypedValue value = new TypedValue();
        getContext().getTheme().resolveAttribute(attr, value, true);
        return value.data;
    }

    private int dp(int value) {
        return Math.round(value * getResources().getDisplayMetrics().density);
    }

    public boolean isHidden() {
        return isHidden;
    }

    public void setHidden(boolean hidden) {
        if (isHidden == hidden) return;
        isHidden = hidden;
        animate()
                .translationY(hidden ? getHeight() : 0f)
                .setDuration(hidden ? 175 : 225)
                .setInterpolator(new FastOutLinearInInterpolator())
                .start();
    }
}
