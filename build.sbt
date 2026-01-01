name := "mood-tracker"
version := "1.0"
scalaVersion := "3.3.4"

// ---- JavaFX (required for ScalaFX) ----
libraryDependencies ++= {
  val osName = System.getProperty("os.name") match {
    case n if n.startsWith("Windows") => "win"
    case n if n.startsWith("Mac")     =>
      val arch = System.getProperty("os.arch")
      if (arch == "aarch64" || arch == "arm64") "mac-aarch64" else "mac"
    case n if n.startsWith("Linux")   => "linux"
    case _ => throw new Exception("Unsupported OS")
  }

  Seq("base", "controls", "fxml", "graphics")
    .map(m => "org.openjfx" % s"javafx-$m" % "21" classifier osName)
}

// ---- Main libraries ----
libraryDependencies ++= Seq(
  "org.scalafx"      %% "scalafx"            % "24.0.2-R36",
  "org.scalikejdbc"  %% "scalikejdbc"        % "4.3.5",
  "org.scalikejdbc"  %% "scalikejdbc-config" % "4.3.5",
  "org.apache.derby" %  "derby"              % "10.17.1.0",
  "org.apache.derby" %  "derbyshared"        % "10.17.1.0",
  "org.apache.derby" %  "derbytools"         % "10.17.1.0"
)

// Required for JavaFX
fork := true

Compile / run / javaOptions ++= Seq(
  "--add-opens", "java.base/java.lang=ALL-UNNAMED",
  "--add-opens", "java.base/java.util=ALL-UNNAMED",
  "--add-opens", "javafx.graphics/com.sun.javafx.tk=ALL-UNNAMED"
)
