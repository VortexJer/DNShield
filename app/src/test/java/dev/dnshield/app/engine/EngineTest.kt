package dev.dnshield.app.engine

import dev.dnshield.app.core.Filter
import org.junit.Assert.assertEquals
import org.junit.Test

/** TTL de las respuestas de bloqueo: una regla propia debe notarse casi al instante al quitarla. */
class EngineTest {
    @Test fun userRuleTtlIsCappedShort() {
        assertEquals(15, blockTtlFor(Filter.Result.BLOCKED_USER, 300))
        assertEquals(15, blockTtlFor(Filter.Result.BLOCKED_USER, 86_400))
        // Si el usuario ya puso un TTL mas corto que el tope, se respeta el suyo (no se alarga).
        assertEquals(5, blockTtlFor(Filter.Result.BLOCKED_USER, 5))
        assertEquals(0, blockTtlFor(Filter.Result.BLOCKED_USER, 0))
    }

    @Test fun listRuleTtlIsUntouched() {
        assertEquals(300, blockTtlFor(Filter.Result.BLOCKED_LIST, 300))
        assertEquals(86_400, blockTtlFor(Filter.Result.BLOCKED_LIST, 86_400))
    }
}
