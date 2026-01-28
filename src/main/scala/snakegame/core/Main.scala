package snakegame.core
import snakegame.bridge.*

object Main {
  def main(args: Array[String]): Unit = {
    //    graphics.putString(0, 0, s"terminal width: ${currentTerminalSize.getColumns}, height: ${currentTerminalSize.getRows}")
    //    graphics.putString(0, 0, "Hello, Lanterna Screen! hhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhh")
    // put the screen area
    //    graphics.fillRectangle(TerminalPosition(2, 2), TerminalSize(180, 48), ' ');
    val mapRenderer = LanternaRenderer()
    val game = GameBuilder()
      .withRectMap(80, 30)
      .obstacle(1, 1)
      .obstacle(2, 2)
      .startSnakeAt(4, 4)
      .withRenderer(mapRenderer)
      .build()
    game.start()

    while (game.isAlive) {
      game.acceptInput()
      game.nextFrame()

      game.reRender()
      Thread.sleep(500)
    }

    game.terminate()

  }
}
