package session_6;

public class JacksonSchema2Pojo_example {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		// it is not a dependency, it is a build plugin
		// https://github.com/joelittlejohn/jsonschema2pojo
		
		/*
	<build>
		<plugins>
			<plugin>
				<groupId>org.jsonschema2pojo</groupId>
				<artifactId>jsonschema2pojo-maven-plugin</artifactId>
				<version>1.2.2</version>
				<configuration>
					<sourceType>json</sourceType>
					<sourceDirectory>${basedir}/src/test/resources/servicenow</sourceDirectory>
					<targetPackage>session_6.servicenow.pojos</targetPackage>
					<outputDirectory>${basedir}/src/test/java</outputDirectory>
					<annotationStyle>none</annotationStyle>
				</configuration>
				<executions>
					<execution>
						<goals>
							<goal>generate</goal>
						</goals>
					</execution>
				</executions>
			</plugin>
		</plugins>
	</build>
		 * 
		 * annotationStyle can be provided as per the library we chose to serialize the pojo class
		 * e.g. jackson, gson, ...
		 * 
		 * once build details are added 
		 * make sure the JRE System Library is set to above Java 17 by
		 * right click JRE System Library -> Select Build Path -> Select Configure Build
		 *  Path -> under 'java build path' -> libraries tab -> double click JRE System Library
		 *  -> in execution environment -> select value above JavaSE-17 (jre)
		 *  then apply and close
		 *  
		 *  
		 *  
		 * right click the project -> Select Run As -> select 4. Maven generate-sources
		 * once the build is generated successfully
		 * refresh the project 
		 * open targetPackage location and the pojo file will be generated
		 * 
		 * */

	}

}
