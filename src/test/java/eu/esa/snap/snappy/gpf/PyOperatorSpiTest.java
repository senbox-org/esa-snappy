package eu.esa.snap.snappy.gpf;


import eu.esa.snap.snappy.SnappyConstants;
import org.esa.snap.core.gpf.GPF;
import org.esa.snap.core.gpf.OperatorSpi;
import org.esa.snap.core.gpf.OperatorSpiRegistry;
import org.esa.snap.runtime.Config;
import org.junit.BeforeClass;
import org.junit.Test;

import java.net.URI;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import static org.junit.Assume.assumeTrue;

/**
 * @author Norman Fomferra
 */
public class PyOperatorSpiTest {

    @BeforeClass
    public static void init() {
        final Path file = PyOperatorTest.getResourceFile("/");
        assertTrue(Files.isDirectory(file));
        Config.instance().preferences().put(SnappyConstants.PYTHON_EXTRA_PATHS_PROPERTY, file.toString());
    }

    /*
     * Note that this test will not execute any Python code. It ensures, that the XML descriptor is
     * correctly looked up.
     */
    @Test
    public void testOperatorSpiIsLoaded() {
        OperatorSpiRegistry registry = GPF.getDefaultInstance().getOperatorSpiRegistry();
        OperatorSpi ndviOpSpi = registry.getOperatorSpi("py_ndvi_op");
        assertNotNull(ndviOpSpi);
        assertEquals("py_ndvi_op", ndviOpSpi.getOperatorAlias());
        assertSame(PyOperator.class, ndviOpSpi.getOperatorClass());
        assertNotNull(ndviOpSpi.getOperatorDescriptor());
        assertEquals("eu.esa.snap.snappy.NdviOp", ndviOpSpi.getOperatorDescriptor().getName());
        assertSame(PyOperator.class, ndviOpSpi.getOperatorDescriptor().getOperatorClass());
    }

    @Test
    public void testPathUriWithSpaces() {

        assumeTrue("Runs only on windows", System.getProperty("os.name").contains("Win"));

        final Path file1 = Path.of("C:\\Program Files (x86)");
        URI uri1 = file1.toUri();
        assertEquals("file:///C:/Program%20Files%20(x86)/", uri1.toString());

        Path path1 = Paths.get(uri1);
        assertEquals("C:\\Program Files (x86)", path1.toString());

        Path path2 = Paths.get(URI.create(file1.toUri().toString()));
        assertEquals("C:\\Program Files (x86)", path2.toString());
        assertEquals(path1, path2);
    }

}
