# kafka-implementation


## Setup Configuration
Download Kafka first

https://www.apache.org/dyn/closer.cgi?path=/kafka/4.3.1/kafka_2.13-4.3.1.tgz


Extract it any folder of your choice


### Generate Kafka Cluster
`bin\windows\kafka-storage.bat random-uuid`

It will generate a clusterid. Copy that.

In this case
4L6g3nShT-eMCtK--X86sw
(Copy it)

### Format Kafka storage

`bin\windows\kafka-storage.bat format --standalone -t <CopiedKey> -c config\server.properties`

### Start Kafka

`bin\windows\kafka-server-start.bat config\server.properties`

kafka will be dployed on  'localhost:9092'

### Create a Topic

`bin\windows\kafka-topics.bat --create --topic <TopicName> --bootstrap-server localhost:9092`

TO get list of all topics use

`bin\windows\kafka-topics.bat --list --bootstrap-server localhost:9092`

### Reload project

