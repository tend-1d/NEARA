package com.salvah.neara.ui.navigation

object Routes {
    const val SPLASH = "splash"; const val ONBOARDING = "onboarding"; const val LOGIN = "login"; const val REGISTER = "register"; const val FORGOT = "forgot"; const val ROLE = "role"
    const val CUSTOMER_HOME = "customer_home"; const val SEARCH = "search"; const val FILTER = "filter"; const val RESULTS = "results"; const val BUSINESS_DIR = "business_directory"
    const val SERVICE_DETAILS = "service_details"; const val BOOK_SERVICE = "book_service"; const val BOOKING_CONFIRM = "booking_confirm"
    const val PRODUCT_DETAILS = "product_details"; const val CART = "cart"; const val ORDER_SUMMARY = "order_summary"; const val VEHICLE = "vehicle"; const val DELIVERY = "delivery"; const val PAYMENT = "payment"; const val PAYMENT_PROCESSING = "payment_processing"; const val TRACKING = "tracking"; const val SUCCESS = "success"; const val HISTORY = "history"; const val TRANSACTION_FILTER = "transaction_filter"; const val ORDER_DETAILS = "order_details"; const val REVIEW = "review"
    const val PROFILE = "profile"; const val SETTINGS = "settings"; const val NOTIFICATIONS = "notifications"; const val SUPPORT = "support"; const val DISCOUNTS = "discounts"
    const val PROVIDER_REGISTER = "provider_register"; const val PROVIDER_VERIFY = "provider_verify"; const val PROVIDER_BUSINESS = "provider_business"; const val PROVIDER_DASH = "provider_dash"; const val INCOMING = "incoming"; const val JOB_DETAILS = "job_details"; const val ACTIVE_JOB = "active_job"; const val EARNINGS = "earnings"; const val PROVIDER_TRANSACTIONS = "provider_transactions"; const val SUBSCRIPTION = "subscription"; const val SERVICE_MANAGE = "service_manage"; const val ADD_SERVICE = "add_service"; const val AVAILABILITY = "availability"; const val PROVIDER_REVIEWS = "provider_reviews"
    const val SUPPLIER_REGISTER = "supplier_register"; const val PRODUCT_SETUP = "product_setup"; const val PRODUCT_LIST = "product_list"; const val ADD_PRODUCT = "add_product"; const val ORDERS_RECEIVED = "orders_received"; const val SUPPLIER_ORDER_DETAILS = "supplier_order_details"; const val DELIVERY_MANAGEMENT = "delivery_management"
    const val ADMIN_DASH = "admin_dash"; const val ADMIN_USERS = "admin_users"; const val ADMIN_PROVIDER_APPROVALS = "admin_provider_approvals"; const val ADMIN_SUPPLIER_APPROVALS = "admin_supplier_approvals"; const val ADMIN_ORDERS = "admin_orders"; const val ADMIN_PAYMENTS = "admin_payments"; const val ADMIN_ANALYTICS = "admin_analytics"; const val ADMIN_SUPPORT = "admin_support"; const val ADMIN_SUGGESTIONS = "admin_suggestions"
    const val LOADING = "loading"; const val SEARCHING = "searching"; const val EMPTY = "empty"; const val ERROR = "error"; const val NO_INTERNET = "no_internet"; const val VERIFICATION_PENDING = "verification_pending"; const val MAP = "map"

    fun dashboardForRole(role: String): String = when (role.lowercase()) {
        "provider" -> PROVIDER_DASH
        "supplier" -> PRODUCT_LIST
        "admin" -> ADMIN_DASH
        else -> CUSTOMER_HOME
    }
}

