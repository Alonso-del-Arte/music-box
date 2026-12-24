package notes

import metronome.EnigmaDurationUnits

import org.junit.jupiter.api.Assertions._
import org.junit.jupiter.api.Test

class SixtyFourthNoteTest {

  @Test def testCountEDUs(): Unit = {
    println("countEDUs")
    val pitch = MusicalNoteTest.choosePitch()
    val note = new SixtyFourthNote(pitch)
    val expected = EnigmaDurationUnits(64)
    val actual = note.countEDUs
    assertEquals(expected, actual)
  }

}
