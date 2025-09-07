module com.sca.avaje.demo {

    requires io.avaje.inject;
    requires org.slf4j;
    requires static lombok;

    // Allows avaje-inject to find our components
    opens com.sca.avaje.demo to io.avaje.inject;

    // you must define the fully qualified class name of the generated classes.
    // if you use an import statement, compilation will fail
    provides io.avaje.inject.spi.InjectExtension with com.sca.avaje.demo.DemoModule;
}