the util package was copied from files from my current workplace, i am used to working with them and can give my best effort with their usage
MainActivity is the entry point and is seen as the hosting app
which is supposed to only start the orchestrator of the module and know as little as possible

instructions to use:
start the app, input the team strengths and press simulate
the strengths are from 0 to 100, to see the most skill differences between the teams it is recommended to use values: 0, 33, 66, 100

in the SimulationPresenter there are some constants that can be adjusted to change the simulation behavior
also inside the function startSimulation there is some commented code which can be uncommented to check the behaviour of head to head results more easily
normally i would write a unit test for this, but it's nice to see whats going on in the UI as well
