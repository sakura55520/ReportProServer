FROM java:8
LABEL "author"="tl"
RUN mkdir /dataunity
COPY ./bin/ /dataunity/bin/
COPY ./config/ /dataunity/config/
COPY ./lib/ /dataunity/lib/
COPY static /dataunity/static
ENV TZ=Asia/Shanghai
EXPOSE 8080
WORKDIR /dataunity
ENTRYPOINT java -server -Xms2G -Xmx2G -Dspring.profiles.active=config -Dfile.encoding=UTF-8 -cp "lib/*" datart.DatartServerApplication