package notes

import metronome.EnigmaDurationUnits

import org.junit.jupiter.api.Assertions._
import org.junit.jupiter.api.Test

class SixteenthNoteTest {

  @Test def testUnicodeSymbol(): Unit = {
    println("symbolUnicode")
    val pitch = MusicalNoteTest.choosePitch()
    val note = new SixteenthNote(pitch)
    val expected = "\uD834\uDD61"
    val actual = note.symbolUnicode
    val message = "Surrogates for sixteenth note symbol"
    assertEquals(expected, actual, message)
  }

  @Test def testCountEDUs(): Unit = {
    println("countEDUs")
    val pitch = MusicalNoteTest.choosePitch()
    val note = new SixteenthNote(pitch)
    val expected = EnigmaDurationUnits(256)
    val actual = note.countEDUs
    assertEquals(expected, actual)
  }

}
