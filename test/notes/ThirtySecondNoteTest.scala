package notes

import org.junit.jupiter.api.Assertions._
import org.junit.jupiter.api.Test

class ThirtySecondNoteTest {

  @Test def testUnicodeSymbol(): Unit = {
    println("symbolUnicode")
    val pitch = MusicalNoteTest.choosePitch()
    val note = new ThirtySecondNote(pitch)
    val expected = "\uD834\uDD62"
    val actual = note.symbolUnicode
    val message = "Surrogates for 32nd note symbol"
    assertEquals(expected, actual, message)
  }

}
