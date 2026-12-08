
**BALAIS_APPDEV2627_1**

Enhancement Instructions:


Enhancement 1: Display the current applicationId and active lab room label (CompLab 1) in the header banner.

Enhancement 2: Add a Clear Log button that resets the on-screen trace without crashing on screen rotation.


Laboratory Discussion: Discuss what happens to Activity lifecycle states during screen rotation versus pressing the Home button, how Logcat helped verify state order, and what setup or Gradle sync issues you encountered.

  
**BALAIS_APPDEV2627_2**

Enhancement Instructions:


Enhancement 1: Add a button to switch between at least three sample stations (PC-07, PC-08, PC-09) before opening StationDetailActivity


Enhancement 2: Use an implicit Intent (Intent.ACTION_VIEW or Intent.ACTION_DIAL) as a quick-support action for lab maintenance contact.


Laboratory Discussion: Compare when to use ConstraintLayout, LinearLayout, and RelativeLayout, and explain the difference between explicit and implicit Intents in LabCheck.

**BALAIS_APPDEV2627_3**

Enhancement Instructions
Enhancement 1: Add a third filter button (Needs Check) so users can isolate Needs Check separately from Issue Logged.

Enhancement 2: Color-code status text distinctly (Ready in green, Needs Check in amber, Issue Logged in red) inside StationAdapter.

Laboratory Discussion
Discuss Fragment vs. Activity responsibilities, why duplicating a fragment in both XML (android:name) and FragmentTransaction causes click interception issues, and how applyCurrentFilter() keeps the UI consistent after returning from StationDetailActivity.