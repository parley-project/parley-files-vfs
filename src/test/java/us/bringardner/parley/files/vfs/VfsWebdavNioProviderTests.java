/*
 * <PRE>
 *
 * Copyright Tony Bringarder 1998, 2026 <A href="http://bringardner.com/tony">Tony Bringardner</A>
 *
 *
 *   Licensed under the Apache License, Version 2.0 (the "License");
 *   you may not use this file except in compliance with the License.
 *   You may obtain a copy of the License at
 *
 *       <A href="http://www.apache.org/licenses/LICENSE-2.0">http://www.apache.org/licenses/LICENSE-2.0</A>
 *
 *   Unless required by applicable law or agreed to in writing, software
 *   distributed under the License is distributed on an "AS IS" BASIS,
 *   WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 *   See the License for the specific language governing permissions and
 *   limitations under the License.
 *  </PRE>
 */
package us.bringardner.parley.files.vfs;

import java.io.IOException;

import org.junit.jupiter.api.Assumptions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import us.bringardner.parley.files.test.AbstractNioProviderTests;
import us.bringardner.parley.logging.testing.ErrorsExpected;

/** java.nio.file.Files over vfswebdav (the shared NIO suite), on Tomcat's WebdavServlet. */
@ErrorsExpected
public class VfsWebdavNioProviderTests extends AbstractNioProviderTests {

	@BeforeAll
	public static void setUpBeforeAll() throws IOException {
		localTestFileDirPath = testFilesDir(VfsWebdavNioProviderTests.class);
		localCacheDirPath = scratchDir("VfsWebdavNioProviderTests");
		remoteTestFileDirPath = "/TestFiles";
		VfsWebdavTestServer s = VfsWebdavTestServer.started();
		server = s;
		factory = s.connect();
	}

	/** VFS's WebDAV sends a file (PUT) when its stream is closed. */
	@Override
	protected boolean forcedWritesAreVisibleBeforeClose() {
		return false;
	}

	/** Sets permission bits, which WebDAV hasn't got (docs/DESIGN.md 17). */
	@Override
	@Test
	public void testFileAttributes() throws Exception {
		Assumptions.abort("WebDAV has no permission bits (DESIGN 17)");
	}

	/** Creates a directory with rwxr-x---, which WebDAV hasn't got. */
	@Override
	@Test
	public void testCreateDir() throws Exception {
		Assumptions.abort("WebDAV has no permission bits (DESIGN 17)");
	}
}
