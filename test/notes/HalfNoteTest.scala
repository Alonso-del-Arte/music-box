package notes

import org.junit.jupiter.api.Assertions._
import org.junit.jupiter.api.Test

class HalfNoteTest {

  @Test def testUnicodeSymbol(): Unit = {
    println("symbolUnicode")
    val pitch = MusicalNoteTest.choosePitch()
    val note = new HalfNote(pitch)
    val expected = "\uD834\uDD5E"
    val actual = note.symbolUnicode
    val message = "Surrogates for half note symbol"
    assertEquals(expected, actual, message)
  }

}
