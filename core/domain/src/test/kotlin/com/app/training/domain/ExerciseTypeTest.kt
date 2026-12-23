package com.app.training.domain

import com.app.training.domain.model.ExerciseType
import org.junit.Assert.assertEquals
import org.junit.Test

class ExerciseTypeTest {

    @Test
    fun testExerciseCycling() {
        assertEquals(ExerciseType.PUSH_UPS, ExerciseType.forSet(1))
        assertEquals(ExerciseType.CRUNCHES, ExerciseType.forSet(2))
        assertEquals(ExerciseType.PLANK, ExerciseType.forSet(3))
        assertEquals(ExerciseType.PUSH_UPS, ExerciseType.forSet(4))
        assertEquals(ExerciseType.CRUNCHES, ExerciseType.forSet(5))
        assertEquals(ExerciseType.PLANK, ExerciseType.forSet(6))
    }
}
