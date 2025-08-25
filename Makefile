clean:
	mvn clean --projects :estrategias-service --also-make --threads=2 --batch-mode

compile:
	mvn clean compile --projects :estrategias-service --also-make --threads=2 --batch-mode

build:
	mvn clean package --projects :estrategias-service --also-make --threads=2 --batch-mode

test:
	mvn clean test --projects :estrategias-service

run-dev:
	mvn quarkus:dev

sonar:
	mvn verify sonar:sonar -Dsonar.projectKey=estrategias-service -Dsonar.host.url=$(sonar) -Dsonar.token=$(sonar-key)