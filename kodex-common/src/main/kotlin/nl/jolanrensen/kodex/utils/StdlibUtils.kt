@file:OptIn(ExperimentalContracts::class)

package nl.jolanrensen.kodex.utils

import kotlin.contracts.ExperimentalContracts
import kotlin.contracts.InvocationKind
import kotlin.contracts.contract

/**
 * Shorthand for `.let { if (condition) block(it) else it }`
 */
inline fun <T : R, R> T.letIf(condition: Boolean, block: (T) -> R): R {
    contract {
        callsInPlace(block, InvocationKind.AT_MOST_ONCE)
    }
    return if (condition) this.let(block) else this
}

/**
 * Shorthand for `.let { if (condition) block(it) else it }`
 */
inline fun <T : R, R> T.letIf(condition: (T) -> Boolean, block: (T) -> R): R {
    contract {
        callsInPlace(condition, InvocationKind.EXACTLY_ONCE)
        callsInPlace(block, InvocationKind.AT_MOST_ONCE)
    }
    return letIf(condition(this), block)
}

inline fun <T> T.alsoIf(condition: Boolean, block: (T) -> Unit): T {
    contract {
        callsInPlace(block, InvocationKind.AT_MOST_ONCE)
    }
    return if (condition) this.also(block) else this
}

inline fun <T> T.alsoIf(condition: (T) -> Boolean, block: (T) -> Unit): T {
    contract {
        callsInPlace(condition, InvocationKind.EXACTLY_ONCE)
        callsInPlace(block, InvocationKind.AT_MOST_ONCE)
    }
    return alsoIf(condition(this), block)
}

inline fun <T : R, R> T.runIf(condition: Boolean, block: T.() -> R): R {
    contract {
        callsInPlace(block, InvocationKind.AT_MOST_ONCE)
    }
    return if (condition) this.run(block) else this
}

inline fun <T : R, R> T.runIf(condition: (T) -> Boolean, block: T.() -> R): R {
    contract {
        callsInPlace(condition, InvocationKind.EXACTLY_ONCE)
        callsInPlace(block, InvocationKind.AT_MOST_ONCE)
    }
    return runIf(condition(this), block)
}

inline fun <T> T.applyIf(condition: Boolean, block: T.() -> Unit): T {
    contract {
        callsInPlace(block, InvocationKind.AT_MOST_ONCE)
    }
    return if (condition) this.apply(block) else this
}

inline fun <T> T.applyIf(condition: (T) -> Boolean, block: T.() -> Unit): T {
    contract {
        callsInPlace(condition, InvocationKind.EXACTLY_ONCE)
        callsInPlace(block, InvocationKind.AT_MOST_ONCE)
    }
    return applyIf(condition(this), block)
}
