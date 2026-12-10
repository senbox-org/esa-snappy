package eu.esa.snap.snappy;


import com.bc.ceres.core.runtime.internal.IOHelper;
import org.esa.snap.core.util.SystemUtils;
import org.junit.Before;
import org.junit.Ignore;
import org.junit.Test;

import java.nio.file.Files;
import java.nio.file.Path;
import java.net.URISyntaxException;
import java.nio.file.Paths;

import static org.junit.Assert.*;


public class EsaSnappyArgsProcessorTest {

    // TODO: currently, tests are ignored by default, as they need adaptation of local paths.
    //       Try to configure something more general.

    Path snapPythonPath;
    Path esaSnappyPath;
    Path snappyPropertiesFilePath;
    Path snappyCustomPath;

    @Before
    public void setUp() {
        snappyPropertiesFilePath = null;
        esaSnappyPath = null;
        snappyCustomPath = null;
        final Path snapApplicationPath = SystemUtils.getApplicationDataDir(true);
        snapPythonPath = snapApplicationPath.resolve(SnappyConstants.SNAP_PYTHON_DIRNAME);
    }


    @Test
    @Ignore
    public void testGetPythonSitePackagesPath_main_install_dir() throws URISyntaxException {
        //test Windows with python.exe in main install dir:
        // before enabling the test, make sure this is an existing Python installation:
        String pyInstallWin = "D:" + IOHelper.SEPARATOR + "olaf" + IOHelper.SEPARATOR + "miniconda3_py310";
        String pyExec = pyInstallWin + IOHelper.SEPARATOR + "python.exe";
        Path actualSitePackagesPath = EsaSnappyArgsProcessor.getPythonSitePackagesPath(pyExec);
        assertNotNull(actualSitePackagesPath);
        String expectedSitePackagesString = pyInstallWin  + "/Lib/site-packages/";
        Path expectedSitePackagesPath = Paths.get(expectedSitePackagesString);
        assertEquals(expectedSitePackagesPath, actualSitePackagesPath);


    }


    @Test
    @Ignore
    public void testGetPythonSitePackagesPath_virtualenv() throws URISyntaxException {
        //test Windows with python.exe in virtual env dir:
        // before enabling the test, make sure this is an existing Python installation:
        String  pyInstallWin = "D:" + IOHelper.SEPARATOR + "olaf" + IOHelper.SEPARATOR + "miniconda3_py38" +
                IOHelper.SEPARATOR + "envs" + IOHelper.SEPARATOR + "testenv_39";
        String  pyExec = pyInstallWin + IOHelper.SEPARATOR + "python.exe";
        Path actualSitePackagesPath = EsaSnappyArgsProcessor.getPythonSitePackagesPath(pyExec);
        assertNotNull(actualSitePackagesPath);
        String  expectedSitePackagesString = pyInstallWin  + "/Lib/site-packages/";
        Path expectedSitePackagesPath = Paths.get(expectedSitePackagesString);
        assertEquals(expectedSitePackagesPath, actualSitePackagesPath);
    }

    @Test
    @Ignore
    public void testCheckIfPathExists() {
        final String existing = "D:" + IOHelper.SEPARATOR + "olaf";
        final String notExisting = "D:" + IOHelper.SEPARATOR + "olaf" + IOHelper.SEPARATOR + "fakedir";
        final Path existingFile = Paths.get(existing);
        final Path notExistingFile = Paths.get(notExisting);
        assertTrue(Files.exists(existingFile));
        assertFalse(Files.exists(notExistingFile));

        final Path existingSubdir = existingFile.toAbsolutePath().resolve("bc");
        final Path notExistingSubdir = existingFile.toAbsolutePath().resolve("not_bc");
        assertTrue(Files.exists(existingSubdir));
        assertFalse(Files.exists(notExistingSubdir));
    }
}
