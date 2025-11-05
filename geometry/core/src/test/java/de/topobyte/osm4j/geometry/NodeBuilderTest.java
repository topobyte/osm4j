package de.topobyte.osm4j.geometry;

import de.topobyte.osm4j.core.model.iface.OsmNode;
import de.topobyte.osm4j.core.model.impl.Node;
import org.junit.Assert;
import org.junit.Test;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.Point;

public class NodeBuilderTest {

    private final NodeBuilder nodeBuilder = new NodeBuilder();

    @Test
    public void testBuildCoordinate() {
        OsmNode node = new Node(1, 1L, 2L);

        Coordinate expected = new Coordinate(1.0, 2.0);
        Coordinate actual = nodeBuilder.buildCoordinate(node);

        Assert.assertEquals(expected, actual);
    }

    @Test
    public void testBuild() {
        OsmNode node = new Node(1, 1L, 2L);

        Coordinate expected = new Coordinate(1.0, 2.0);
        Point actual = nodeBuilder.build(node);
        Assert.assertEquals(expected, actual.getCoordinate());
    }
}
