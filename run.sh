javac -cp ../../lib/servlet-api.jar:../../lib/* -d ./WEB-INF/classes/ ./WEB-INF/src/*/*.java
rm -rf ./logs
mkdir ./logs
../../bin/catalina.sh run > ./logs/log
