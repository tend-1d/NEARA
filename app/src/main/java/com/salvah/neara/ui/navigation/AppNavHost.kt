package com.salvah.neara.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.salvah.neara.ui.screens.account.*
import com.salvah.neara.ui.screens.admin.*
import com.salvah.neara.ui.screens.auth.*
import com.salvah.neara.ui.screens.customer.*
import com.salvah.neara.ui.screens.home.CustomerHomeScreen
import com.salvah.neara.ui.screens.onboarding.OnboardingScreen
import com.salvah.neara.ui.screens.preview.PreviewGalleryScreen
import com.salvah.neara.ui.screens.provider.*
import com.salvah.neara.ui.screens.supplier.*
import com.salvah.neara.ui.screens.system.*

@Composable
fun AppNavHost() {
    val nav = rememberNavController()
    NavHost(navController = nav, startDestination = Routes.SPLASH) {
        composable(Routes.SPLASH) { SplashScreen(nav) }
        composable(Routes.ONBOARDING) { OnboardingScreen(nav) }
        composable(Routes.LOGIN) { LoginScreen(nav) }
        composable(Routes.REGISTER) { RegisterScreen(nav) }
        composable(Routes.FORGOT) { ForgotPasswordScreen(nav) }
        composable(Routes.ROLE) { RoleSelectionScreen(nav) }
        composable(Routes.CUSTOMER_HOME) { CustomerHomeScreen(nav) }
        composable(Routes.SEARCH) { SearchScreen(nav) }
        composable(Routes.FILTER) { FilterScreen(nav) }
        composable(Routes.RESULTS) { SearchResultsScreen(nav) }
        composable(Routes.BUSINESS_DIR) { BusinessDirectoryScreen(nav) }
        composable(Routes.SERVICE_DETAILS) { ServiceProviderDetailsScreen(nav) }
        composable(Routes.BOOK_SERVICE) { BookServiceScreen(nav) }
        composable(Routes.BOOKING_CONFIRM) { BookingConfirmationScreen(nav) }
        composable(Routes.PRODUCT_DETAILS) { ProductDetailsScreen(nav) }
        composable(Routes.CART) { CartScreen(nav) }
        composable(Routes.ORDER_SUMMARY) { OrderSummaryScreen(nav) }
        composable(Routes.VEHICLE) { VehicleSelectionScreen(nav) }
        composable(Routes.DELIVERY) { DeliveryDetailsScreen(nav) }
        composable(Routes.PAYMENT) { PaymentScreen(nav) }
        composable(Routes.PAYMENT_PROCESSING) { PaymentProcessingScreen(nav) }
        composable(Routes.TRACKING) { OrderTrackingScreen(nav) }
        composable(Routes.SUCCESS) { OrderSuccessScreen(nav) }
        composable(Routes.HISTORY) { OrderHistoryScreen(nav) }
        composable(Routes.TRANSACTION_FILTER) { TransactionFilterScreen(nav) }
        composable(Routes.ORDER_DETAILS) { OrderDetailsScreen(nav) }
        composable(Routes.REVIEW) { RatingsReviewScreen(nav) }
        composable(Routes.PROFILE) { ProfileScreen(nav) }
        composable(Routes.SETTINGS) { SettingsScreen(nav) }
        composable(Routes.NOTIFICATIONS) { NotificationsScreen(nav) }
        composable(Routes.SUPPORT) { CustomerSupportScreen(nav) }
        composable(Routes.DISCOUNTS) { DiscountsScreen(nav) }
        composable(Routes.PROVIDER_REGISTER) { ProviderRegistrationScreen(nav) }
        composable(Routes.PROVIDER_VERIFY) { VerificationUploadScreen(nav) }
        composable(Routes.PROVIDER_BUSINESS) { BusinessSetupScreen(nav) }
        composable(Routes.PROVIDER_DASH) { ProviderDashboardScreen(nav) }
        composable(Routes.INCOMING) { IncomingRequestsScreen(nav) }
        composable(Routes.JOB_DETAILS) { JobDetailsScreen(nav) }
        composable(Routes.ACTIVE_JOB) { ActiveJobTrackingScreen(nav) }
        composable(Routes.EARNINGS) { EarningsScreen(nav) }
        composable(Routes.PROVIDER_TRANSACTIONS) { ProviderTransactionHistoryScreen(nav) }
        composable(Routes.SUBSCRIPTION) { SubscriptionScreen(nav) }
        composable(Routes.SERVICE_MANAGE) { ServicesManagementScreen(nav) }
        composable(Routes.ADD_SERVICE) { AddEditServiceScreen(nav) }
        composable(Routes.AVAILABILITY) { AvailabilityToggleScreen(nav) }
        composable(Routes.PROVIDER_REVIEWS) { ProviderReviewsScreen(nav) }
        composable(Routes.SUPPLIER_REGISTER) { SupplierRegistrationScreen(nav) }
        composable(Routes.PRODUCT_SETUP) { ProductSetupScreen(nav) }
        composable(Routes.PRODUCT_LIST) { ProductListScreen(nav) }
        composable(Routes.ADD_PRODUCT) { AddEditProductScreen(nav) }
        composable(Routes.ORDERS_RECEIVED) { OrdersReceivedScreen(nav) }
        composable(Routes.SUPPLIER_ORDER_DETAILS) { SupplierOrderDetailsScreen(nav) }
        composable(Routes.DELIVERY_MANAGEMENT) { DeliveryManagementScreen(nav) }
        composable(Routes.ADMIN_DASH) { AdminDashboardScreen(nav) }
        composable(Routes.ADMIN_USERS) { UsersManagementScreen(nav) }
        composable(Routes.ADMIN_PROVIDER_APPROVALS) { ProvidersApprovalScreen(nav) }
        composable(Routes.ADMIN_SUPPLIER_APPROVALS) { SuppliersApprovalScreen(nav) }
        composable(Routes.ADMIN_ORDERS) { OrdersMonitoringScreen(nav) }
        composable(Routes.ADMIN_PAYMENTS) { PaymentsDashboardScreen(nav) }
        composable(Routes.ADMIN_ANALYTICS) { AnalyticsChartsScreen(nav) }
        composable(Routes.ADMIN_SUPPORT) { ComplaintsSupportScreen(nav) }
        composable(Routes.ADMIN_SUGGESTIONS) { BusinessSuggestionsScreen(nav) }
        composable(Routes.LOADING) { LoadingScreen(nav) }
        composable(Routes.SEARCHING) { SearchingNearbyScreen(nav) }
        composable(Routes.EMPTY) { EmptyStateScreen(nav) }
        composable(Routes.ERROR) { ErrorScreen(nav) }
        composable(Routes.NO_INTERNET) { NoInternetScreen(nav) }
        composable(Routes.VERIFICATION_PENDING) { VerificationPendingScreen(nav) }
        composable(Routes.MAP) { MapTrackingScreen(nav) }
    }
}
