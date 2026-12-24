package notes

import metronome.EnigmaDurationUnits
import tuner.Pitch

abstract class MusicalNote(pitch: Pitch) {

  def symbolFinaleFont: String

  def symbolUnicode: String

  /**
   * Gives the duration of this note in Enigma Duration Units (EDUs). The
   * duration of the note in fractions of a second depends on the tempo.
   * @return The duration of this note in EDUs.
   */
  def countEDUs: EnigmaDurationUnits

}
