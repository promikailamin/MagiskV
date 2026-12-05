package su.android.utils

import android.view.View
import androidx.core.view.isInvisible
import androidx.core.view.isVisible

object MotionRevealHelper {

    fun withViews(
        revealable: View,
        fab: View,
        expanded: Boolean
    ) {
        revealable.animate().cancel()
        fab.animate().cancel()

        if (expanded) {
            revealable.isVisible = true
            revealable.alpha = 0f
            revealable.animate().alpha(1f).setDuration(200).start()

            fab.animate()
                .alpha(0f)
                .translationY(fab.height.toFloat())
                .setDuration(200)
                .withEndAction { fab.isInvisible = true }
                .start()
        } else {
            revealable.animate()
                .alpha(0f)
                .setDuration(200)
                .withEndAction { revealable.isInvisible = true }
                .start()

            fab.isVisible = true
            fab.alpha = 0f
            fab.translationY = fab.height.toFloat()
            fab.animate()
                .alpha(1f)
                .translationY(0f)
                .setDuration(200)
                .start()
        }
    }
}
