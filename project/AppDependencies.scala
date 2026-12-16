import sbt.*

object AppDependencies {

  private val playVersion      = "play-30"
  private val hmrcMongoFeatureTogglesClientVersion = "3.2.0"

  val compile: Seq[ModuleID] = Seq(
    play.sbt.PlayImport.ws,
    play.sbt.PlayImport.caffeine,
    "org.typelevel" %% "cats-core"                                  % "2.13.0",
    "uk.gov.hmrc"   %% s"sca-wrapper-$playVersion"                  % "6.6.0",
    "uk.gov.hmrc"   %% s"mongo-feature-toggles-client-$playVersion" % hmrcMongoFeatureTogglesClientVersion
  )

  val test: Seq[ModuleID] = Seq(
    "uk.gov.hmrc"       %% s"mongo-feature-toggles-client-test-$playVersion" % hmrcMongoFeatureTogglesClientVersion,
    "org.scalatestplus" %% "scalacheck-1-18"               % "3.2.19.0",
    "org.jsoup"          % "jsoup"                         % "1.22.2"
  ).map(_ % Test)

  def apply(): Seq[ModuleID] = compile ++ test
}
