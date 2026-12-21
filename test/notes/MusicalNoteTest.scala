package notes

import scala.util.Random

import tuner.Pitch

private[notes] object MusicalNoteTest {

  /**
   * Pseudorandomly chooses a pitch available on a standard 88-key piano.
   * @return A pitch. For example, the pitch with MIDI note number 54, F&sharp;3
   *         or G&flat;3.
   */
  def choosePitch(): Pitch = {
    val noteNumber = Random.nextInt(88) + 21
    new Pitch(noteNumber.toByte)
  }

}
