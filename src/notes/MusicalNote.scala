package notes

import metronome.EnigmaDurationUnits
import tuner.Pitch

abstract class MusicalNote(pitch: Pitch) {

  def symbolFinaleFont: String

  def symbolUnicode: String

  def reckonEDUs: EnigmaDurationUnits

}
