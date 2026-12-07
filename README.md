[//]: # " Copyright (c) 2026 Contributors to the Eclipse Foundation. "
[//]: # " Copyright (c) 2018, 2022 Oracle and/or its affiliates. All rights reserved. "
[//]: # "  "
[//]: # " This program and the accompanying materials are made available under the "
[//]: # " terms of the Eclipse Distribution License v. 1.0, which is available at "
[//]: # " http://www.eclipse.org/org/documents/edl-v10.php. "
[//]: # "  "
[//]: # " SPDX-License-Identifier: BSD-3-Clause "

# Jakarta XML Binding project

[![Build Status](https://github.com/jakartaee/jaxb-api/actions/workflows/maven.yml/badge.svg?branch=master)](https://github.com/jakartaee/jaxb-api/actions/workflows/maven.yml?branch=master)

Jakarta XML Binding provides an API and tools that automate the mapping
between XML documents and Java objects.

This repository contains the API (`jakarta.xml.bind:jakarta.xml.bind-api`, JPMS
module `jakarta.xml.bind`) and the specification document. It does not contain
a binding runtime; for that, use an implementation such as
[Eclipse Implementation of JAXB](https://github.com/eclipse-ee4j/jaxb-ri).

## Build Requirements

- [Apache Maven](https://maven.apache.org/) **3.9.0 or newer**
- Java Development Kit **21+** to build
- Java Development Kit **17+** to run

## License

* The API source code is licensed under the
  [Eclipse Distribution License (EDL) v1.0](https://www.eclipse.org/org/documents/edl-v10.php)
  (SPDX: `BSD-3-Clause`), see [LICENSE.md](LICENSE.md).
* The specification sources in `spec` are licensed under the
  [Eclipse Public License (EPL) v2.0](https://www.eclipse.org/legal/epl-2.0/) or the
  [GNU General Public License v2 with Classpath Exception](https://www.gnu.org/software/classpath/license.html),
  see [spec/LICENSE](spec/LICENSE).
* Published jars carry their license in `META-INF/LICENSE.md`.

You’ll find the text of the licenses in the workspace in various `LICENSE.md` files.
Don’t let the presence of these license files in the workspace confuse you into thinking
that they apply to all files in the workspace.

You should always read the license file included with every download, and read
the license text included in every source file.

## Contributing

Contributions are welcome. All contributors must have a signed
[Eclipse Contributor Agreement (ECA)](https://www.eclipse.org/legal/ECA.php)
that matches the author email of their commits. See [CONTRIBUTING.md](CONTRIBUTING.md)
for details, and [SECURITY.md](SECURITY.md) for how to report vulnerabilities

## Links

* [Jakarta XML Binding TCK](https://github.com/jakartaee/jaxb-tck)
* [jaxb-dev mailing list](https://accounts.eclipse.org/mailing-list/jaxb-dev) (jaxb-dev@eclipse.org)
* [Eclipse Implementation of JAXB (jaxb-ri)](https://github.com/eclipse-ee4j/jaxb-ri)
* [Project home page](https://projects.eclipse.org/projects/ee4j.jaxb)
