package common.steps;

/**
 * Abstract base class for all Cucumber common.steps
 */
public abstract class Steps {

    public World world;

    /**
     * Constructor to pass shared 'World' object between common.steps.
     * @param world
     */
    public Steps(World world) { this.world = world; }
}
