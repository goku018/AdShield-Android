package com.adshield.browser

/**
 * Reserved integration boundary for the full filter-list engine.
 *
 * The current GeckoView prototype uses Gecko's built-in Enhanced Tracking
 * Protection in STRICT mode. This class is intentionally not wired to pretend
 * that a short host list is equivalent to EasyList/uBlock filter semantics.
 */
interface AdBlocker {
    fun shouldBlock(url: String, resourceType: String? = null): Boolean
}
