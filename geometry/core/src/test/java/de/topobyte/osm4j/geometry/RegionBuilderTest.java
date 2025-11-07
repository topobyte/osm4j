package de.topobyte.osm4j.geometry;

import de.topobyte.osm4j.core.access.OsmIterator;
import de.topobyte.osm4j.core.dataset.InMemoryMapDataSet;
import de.topobyte.osm4j.core.dataset.MapDataSetLoader;
import de.topobyte.osm4j.core.model.iface.OsmRelation;
import de.topobyte.osm4j.core.resolve.EntityNotFoundException;
import de.topobyte.osm4j.xml.dynsax.OsmXmlIterator;
import org.junit.Assert;
import org.junit.Test;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.geom.GeometryFactory;

import java.io.InputStream;

public class RegionBuilderTest {
    private final RegionBuilder regionBuilder = new RegionBuilder();
    private final GeometryFactory geometryFactory = new GeometryFactory();

    private static final int NUMBER_OF_RUNS = 1;

    @Test
    public void r1239458() throws EntityNotFoundException {
        buildAndValidate(1239458, 211289, 0.8467330087);
    }

    @Test
    public void r53963() throws EntityNotFoundException {
        buildAndValidate(53963, 38924, 0.1577874571);
    }

    @Test
    public void r13766863() throws EntityNotFoundException {
        buildAndValidate(13766863, 449, 0.0001151327);
    }

    private void buildAndValidate(long id, int numberOfPoints, double areaSize) throws EntityNotFoundException {
        for (int i = 0; i < NUMBER_OF_RUNS; i++) {
            RegionBuilderResult result = getRegionBuilderResult(id);

            Assert.assertEquals(0, result.getCoordinates().size());
            Assert.assertEquals(0, result.getLineStrings().size());
            Assert.assertNotNull(result.getMultiPolygon());

            Geometry geometry = result.toGeometry(geometryFactory);
            Assert.assertNotNull(geometry);
            Assert.assertEquals(1, geometry.getNumGeometries());

            Assert.assertEquals(numberOfPoints, geometry.getNumPoints());
            Assert.assertEquals(areaSize, geometry.getArea(), 0.0000000001);
        }
    }

    private RegionBuilderResult getRegionBuilderResult(long id) throws EntityNotFoundException {
        String fileName = String.format("r%s.osm", id);

        InputStream input = Thread.currentThread().getContextClassLoader()
                .getResourceAsStream(fileName);
        OsmIterator iterator = new OsmXmlIterator(input, false);
        InMemoryMapDataSet data = MapDataSetLoader.read(iterator, false, false,
                true);

        OsmRelation relation = data.getRelations().get(id);

        return regionBuilder.build(relation, data);
    }
}
