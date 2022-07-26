#!/bin/sh

while true
do
  var=$(git pull)
  echo output is
  echo $var
  sleep 10
done
