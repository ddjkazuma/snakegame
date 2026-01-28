enablePlugins(JavaAppPackaging)
ThisBuild / version := "0.1.0-SNAPSHOT"

ThisBuild / scalaVersion := "3.7.4"

libraryDependencies ++= Seq(
  "com.googlecode.lanterna" % "lanterna" % "3.1.1"
)

lazy val root = (project in file("."))
  .settings(
    name := "scala_demo"
  )
