package notes

import org.junit.jupiter.api.Assertions._
import org.junit.jupiter.api.Test

class EighthNoteTest {

  @Test def testUnicodeSymbol(): Unit = {
    println("symbolUnicode")
    val note = new EighthNote
    val expected = ('\uD834', '\uDD60')
    val actual = note.symbolUnicode
    assertEquals(expected, actual)
  }

}
