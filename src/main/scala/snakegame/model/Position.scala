package snakegame.model

opaque type Position = (Int, Int)

object Position:
  def apply(column: Int, row: Int): Position = (column, row)

  def unapply(position: Position): (Int, Int) = {
    (position._1, position._2)
  }

  extension (p: Position)
    def column: Int = p._1
    def row: Int = p._2
    def next(dir: Direction): Position = {
      p match {
        case (x, y) => dir match {
          case Direction.Up => (x, y - 1)
          case Direction.Down => (x, y + 1)
          case Direction.Left => (x - 1, y)
          case Direction.Right => (x + 1, y)
        }
      }
    }