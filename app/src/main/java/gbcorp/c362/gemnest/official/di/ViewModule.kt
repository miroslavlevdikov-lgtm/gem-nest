package gbcorp.c362.gemnest.official.di

import gbcorp.c362.gemnest.official.ui.viewmodel.GMNSTAppViewModel
import gbcorp.c362.gemnest.official.ui.viewmodel.GMNSTCartViewModel
import gbcorp.c362.gemnest.official.ui.viewmodel.GMNSTCheckoutViewModel
import gbcorp.c362.gemnest.official.ui.viewmodel.GMNSTOnboardingVM
import gbcorp.c362.gemnest.official.ui.viewmodel.GMNSTOrderViewModel
import gbcorp.c362.gemnest.official.ui.viewmodel.GMNSTProductDetailsViewModel
import gbcorp.c362.gemnest.official.ui.viewmodel.GMNSTProductViewModel
import gbcorp.c362.gemnest.official.ui.viewmodel.GMNSTSplashVM
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val viewModule = module {
    viewModel {
        GMNSTAppViewModel(
            cartRepository = get()
        )
    }

    viewModel {
        GMNSTSplashVM(
            onboardingRepository = get()
        )
    }

    viewModel {
        GMNSTOnboardingVM(
            onboardingRepository = get()
        )
    }

    viewModel {
        GMNSTProductViewModel(
            productRepository = get(),
            cartRepository = get(),
        )
    }

    viewModel {
        GMNSTProductDetailsViewModel(
            productRepository = get(),
            cartRepository = get(),
        )
    }

    viewModel {
        GMNSTCheckoutViewModel(
            cartRepository = get(),
            productRepository = get(),
            orderRepository = get(),
        )
    }

    viewModel {
        GMNSTCartViewModel(
            cartRepository = get(),
            productRepository = get(),
        )
    }

    viewModel {
        GMNSTOrderViewModel(
            orderRepository = get(),
        )
    }
}