package notes

import metronome.EnigmaDurationUnits

import org.junit.jupiter.api.Assertions._
import org.junit.jupiter.api.Test

class EighthNoteTest {

  @Test def testUnicodeSymbol(): Unit = {
    println("symbolUnicode")
    val pitch = MusicalNoteTest.choosePitch()
    val note = new EighthNote(pitch)
    val expected = "\uD834\uDD60"
    val actual = note.symbolUnicode
    val message = "Surrogates for eighth note symbol"
    assertEquals(expected, actual, message)
  }

  @Test def testCountEDUs(): Unit = {
    println("countEDUs")
    val pitch = MusicalNoteTest.choosePitch()
    val note = new EighthNote(pitch)
    val expected = EnigmaDurationUnits(512)
    val actual = note.countEDUs
    assertEquals(expected, actual)
  }

}
