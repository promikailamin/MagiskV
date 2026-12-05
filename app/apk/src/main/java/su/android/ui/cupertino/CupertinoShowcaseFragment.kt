package su.android.ui.cupertino

import android.os.Bundle
import android.view.View
import androidx.compose.ui.platform.ViewCompositionStrategy
import su.android.R
import su.android.core.R as CoreR
import su.android.arch.BaseFragment
import su.android.arch.viewModel
import su.android.databinding.FragmentCupertinoMd2Binding

class CupertinoShowcaseFragment : BaseFragment<FragmentCupertinoMd2Binding>() {

    override val layoutRes = R.layout.fragment_cupertino_md2
    override val viewModel by viewModel<CupertinoViewModel>()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.cupertinoContent.apply {
            setViewCompositionStrategy(
                ViewCompositionStrategy.DisposeOnViewTreeLifecycleDestroyed
            )
            setContent {
                CupertinoShowcase()
            }
        }
    }

    override fun onStart() {
        super.onStart()
        activity?.title = getString(CoreR.string.cupertino_design)
    }
}
