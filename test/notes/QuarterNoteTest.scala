package notes

import org.junit.jupiter.api.Assertions._
import org.junit.jupiter.api.Test

class QuarterNoteTest {

  @Test def testUnicodeSymbol(): Unit = {
    println("symbolUnicode")
    val note = new QuarterNote
    val expected = ('\uD834', '\uDD5F')
    val actual = note.symbolUnicode
    val message = s"Surrogates for ${expected._1}${expected._2}"
    assertEquals(expected, actual, message)
  }

}
