package snakegame.event

import snakegame.model.*

sealed trait Event
case class Moving(direction: Direction) extends Event