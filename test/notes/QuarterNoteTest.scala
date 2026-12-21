package notes

import org.junit.jupiter.api.Assertions._
import org.junit.jupiter.api.Test

class QuarterNoteTest {

  @Test def testUnicodeSymbol(): Unit = {
    println("symbolUnicode")
    val pitch = MusicalNoteTest.choosePitch()
    val note = new QuarterNote(pitch)
    val expected = "\uD834\uDD5F"
    val actual = note.symbolUnicode
    val message = "Surrogates for quarter note"
    assertEquals(expected, actual, message)
  }

}
