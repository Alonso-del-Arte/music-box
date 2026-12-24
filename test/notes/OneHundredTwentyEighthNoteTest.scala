package notes

import metronome.EnigmaDurationUnits

import org.junit.jupiter.api.Assertions._
import org.junit.jupiter.api.Test

class OneHundredTwentyEighthNoteTest {

  @Test def testCountEDUs(): Unit = {
    println("countEDUs")
    val pitch = MusicalNoteTest.choosePitch()
    val note = new OneHundredTwentyEighthNote(pitch)
    val expected = EnigmaDurationUnits(32)
    val actual = note.countEDUs
    assertEquals(expected, actual)
  }

}
