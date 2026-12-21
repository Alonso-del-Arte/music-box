package notes

import org.junit.jupiter.api.Assertions._
import org.junit.jupiter.api.Test

class WholeNoteTest {

  @Test def testUnicodeSymbol(): Unit = {
    println("symbolUnicode")
    val pitch = MusicalNoteTest.choosePitch()
    val note = new WholeNote(pitch)
    val expected = "\uD834\uDD5D"
    val actual = note.symbolUnicode
    val message = "Surrogates for whole note symbol"
    assertEquals(expected, actual, message)
  }

}
