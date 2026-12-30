package com.botvelas.app

import android.accessibilityservice.AccessibilityService
import android.view.accessibility.AccessibilityEvent

/**
 * Detection-only foundation. Trading actions intentionally remain disabled until
 * the app can positively identify DEMO mode, the selected asset, payout, amount,
 * expiry and the exact order controls on the user's Quotex screen.
 */
class QuotexAccessibilityService : AccessibilityService() {
    override fun onAccessibilityEvent(event: AccessibilityEvent?) {
        val activePackage = event?.packageName?.toString() ?: return
        if (activePackage.contains("quotex", ignoreCase = true)) {
            // TODO: inspect visible UI nodes and publish a verified screen state.
            // No clicks are issued in this foundation build.
        }
    }

    override fun onInterrupt() = Unit
}
