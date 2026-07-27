ThisBuild / scalaVersion := "2.13.12"
ThisBuild / organization := "ai.endor.nattest"
lazy val root = (project in file("."))
  .settings(
    name := "sbt-nat-test",
    libraryDependencies += "com.typesafe" % "config" % "1.4.2"
  )
