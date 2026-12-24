package notes

import metronome.EnigmaDurationUnits

import org.junit.jupiter.api.Assertions._
import org.junit.jupiter.api.Test

class QuadrupleWholeNoteTest {

  @Test def testCountEDUs(): Unit = {
    println("countEDUs")
    val pitch = MusicalNoteTest.choosePitch()
    val note = new QuadrupleWholeNote(pitch)
    val expected = EnigmaDurationUnits(16384)
    val actual = note.countEDUs
    assertEquals(expected, actual)
  }

}
