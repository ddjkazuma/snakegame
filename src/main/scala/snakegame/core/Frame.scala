package snakegame.core

sealed trait Frame {
  def points(): Array[Point]
}
