FROM ubuntu:latest
LABEL authors="agarc"

ENTRYPOINT ["top", "-b"]