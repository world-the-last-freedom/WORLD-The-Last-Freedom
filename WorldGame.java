package com.worldlastfreedom.game;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.PerspectiveCamera;
import com.badlogic.gdx.graphics.VertexAttributes;
import com.badlogic.gdx.graphics.g3d.Environment;
import com.badlogic.gdx.graphics.g3d.Material;
import com.badlogic.gdx.graphics.g3d.Model;
import com.badlogic.gdx.graphics.g3d.ModelBatch;
import com.badlogic.gdx.graphics.g3d.ModelInstance;
import com.badlogic.gdx.graphics.g3d.attributes.ColorAttribute;
import com.badlogic.gdx.graphics.g3d.environment.DirectionalLight;
import com.badlogic.gdx.graphics.g3d.utils.ModelBuilder;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.utils.Array;

public class WorldGame extends ApplicationAdapter {
    private PerspectiveCamera camera;
    private ModelBatch modelBatch;
    private Environment environment;

    private Model groundModel;
    private Model trunkModel;
    private Model crownModel;
    private Model rockModel;

    private final Array<ModelInstance> worldObjects = new Array<ModelInstance>();
    private final Vector3 forward = new Vector3();
    private final Vector3 right = new Vector3();

    @Override
    public void create() {
        modelBatch = new ModelBatch();

        camera = new PerspectiveCamera(67f, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        camera.position.set(0f, 3.2f, 9f);
        camera.lookAt(0f, 1f, 0f);
        camera.near = 0.1f;
        camera.far = 180f;
        camera.update();

        environment = new Environment();
        environment.set(new ColorAttribute(
                ColorAttribute.AmbientLight, 0.72f, 0.74f, 0.78f, 1f));
        environment.add(new DirectionalLight().set(
                0.9f, 0.88f, 0.78f, -0.5f, -1f, -0.3f));

        createWorld();
    }

    private void createWorld() {
        ModelBuilder builder = new ModelBuilder();
        long attributes = VertexAttributes.Usage.Position | VertexAttributes.Usage.Normal;

        groundModel = builder.createBox(
                100f, 0.25f, 100f,
                new Material(ColorAttribute.createDiffuse(0.19f, 0.29f, 0.18f, 1f)),
                attributes);

        trunkModel = builder.createCylinder(
                0.42f, 3.2f, 0.42f, 8,
                new Material(ColorAttribute.createDiffuse(0.25f, 0.14f, 0.08f, 1f)),
                attributes);

        crownModel = builder.createCone(
                2.8f, 4.8f, 2.8f, 8,
                new Material(ColorAttribute.createDiffuse(0.08f, 0.25f, 0.12f, 1f)),
                attributes);

        rockModel = builder.createSphere(
                1.6f, 1f, 1.4f, 12, 8,
                new Material(ColorAttribute.createDiffuse(0.28f, 0.29f, 0.27f, 1f)),
                attributes);

        worldObjects.add(new ModelInstance(groundModel, 0f, -0.15f, 0f));

        for (int i = 0; i < 34; i++) {
            float x = (float) Math.sin(i * 12.31) * (8f + (i % 5) * 3f);
            float z = (float) Math.cos(i * 7.17) * (8f + (i % 6) * 3f);

            worldObjects.add(new ModelInstance(trunkModel, x, 1.55f, z));
            worldObjects.add(new ModelInstance(crownModel, x, 4.25f, z));
        }

        for (int i = 0; i < 12; i++) {
            float x = (float) Math.sin(i * 4.7) * (5f + i * 1.4f);
            float z = (float) Math.cos(i * 3.9) * (5f + i * 1.2f);
            worldObjects.add(new ModelInstance(rockModel, x, 0.45f, z));
        }
    }

    @Override
    public void render() {
        float delta = Math.min(Gdx.graphics.getDeltaTime(), 0.04f);
        updateMovement(delta);

        Gdx.gl.glViewport(0, 0, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        Gdx.gl.glClearColor(0.48f, 0.65f, 0.76f, 1f);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT | GL20.GL_DEPTH_BUFFER_BIT);
        Gdx.gl.glEnable(GL20.GL_DEPTH_TEST);

        camera.update();
        modelBatch.begin(camera);
        for (ModelInstance instance : worldObjects) {
            modelBatch.render(instance, environment);
        }
        modelBatch.end();
    }

    private void updateMovement(float delta) {
        float speed = Gdx.input.isKeyPressed(Input.Keys.SHIFT_LEFT) ? 9f : 5f;

        forward.set(camera.direction.x, 0f, camera.direction.z).nor();
        right.set(forward).crs(Vector3.Y).nor();

        if (Gdx.input.isKeyPressed(Input.Keys.W)) {
            camera.position.mulAdd(forward, speed * delta);
        }
        if (Gdx.input.isKeyPressed(Input.Keys.S)) {
            camera.position.mulAdd(forward, -speed * delta);
        }
        if (Gdx.input.isKeyPressed(Input.Keys.A)) {
            camera.position.mulAdd(right, speed * delta);
        }
        if (Gdx.input.isKeyPressed(Input.Keys.D)) {
            camera.position.mulAdd(right, -speed * delta);
        }

        camera.position.y = 3.2f;

        if (Gdx.input.isKeyJustPressed(Input.Keys.ESCAPE)) {
            Gdx.app.exit();
        }
    }

    @Override
    public void resize(int width, int height) {
        camera.viewportWidth = width;
        camera.viewportHeight = height;
        camera.update();
    }

    @Override
    public void dispose() {
        modelBatch.dispose();
        groundModel.dispose();
        trunkModel.dispose();
        crownModel.dispose();
        rockModel.dispose();
    }
}
