package notes

import metronome.EnigmaDurationUnits

import org.junit.jupiter.api.Assertions._
import org.junit.jupiter.api.Test

class DoubleWholeNoteTest {

  @Test def testCountEDUs(): Unit = {
    println("countEDUs")
    val pitch = MusicalNoteTest.choosePitch()
    val note = new DoubleWholeNote(pitch)
    val expected = EnigmaDurationUnits(8192)
    val actual = note.countEDUs
    assertEquals(expected, actual)
  }

}
