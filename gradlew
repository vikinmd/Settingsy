#!/usr/bin/env sh

#
# Copyright o 2015-2024 The Gradle authors.
#
# Licensed under the Apache License, Version 2.0 (the "License");
# you may not use this file except in compliance with the License.
# You may obtain a copy of the License at
#
#      https://www.apache.org/licenses/LICENSE-2.0
#
# Unless required by applicable law or agreed to in writing, software
# distributed under the License is distributed on an "AS IS" BASIS,
# WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
# See the License for the specific language governing permissions and
# limitations under the License.
#

# Attempt to set APP_HOME
# Resolve links: $0 may be a link
PRG="$0"
while [ -h "$PRG" ] ; do
    ls=`ls -ld "$PRG"`
    link=`expr "$ls" : '.*-> \(.*\)$'`
    expr "$link" : '/.*' > /dev/null && PRG="$link" || PRG=`dirname "$PRG"`/"$link"
done
SAVED="`pwd`"
cd "`dirname "$PRG"`" >/dev/null
APP_HOME="`pwd -P`"
cd "$SAVED" >/dev/null

APP_NAME="Gradle"
APP_BASE_NAME=`basename "$0"`

# Add default JVM options here. You can also use JAVA_OPTS and GRADLE_OPTS to pass JVM options to this script.
DEFAULT_JVM_OPTS='"-Xmx64m" "-Xms64m"'

# Use the maximum available, or set MAX_FD to the maximum number of file descriptors
if [ -n "$MAX_FD" ] ; then
    MAX_FD_LIMIT="$MAX_FD"
fi

warn ( ) {
    echo "$*"
}

die ( ) {
    echo
    echo "$*"
    echo
    exit 1
}

# OS specific support (must be 'true' or 'false').
cygwin=false
msys=false
darwin=false
nonstop=false
case "`uname`" in
  CYGWIN* )
    cygwin=true
    ;;
  Darwin* )
    darwin=true
    ;;
  MINGW* )
    msys=true
    ;;
  NONSTOP* )
    nonstop=true
    ;;
esac

# Determine the Java command to use to start the JVM.
if [ -n "$JAVA_HOME" ] ; then
    if [ -x "$JAVA_HOME/jre/sh/java" ] ; then
        # IBM's JDK on AIX uses special locations for the java executable
        JAVACMD="$JAVA_HOME/jre/sh/java"
    else
        JAVACMD="$JAVA_HOME/bin/java"
    fi
    if [ ! -x "$JAVACMD" ] ; then
        die "ERROR: JAVA_HOME is set to an invalid directory: $JAVA_HOME

Please set the JAVA_HOME variable in your environment to match the
location of your Java installation."
    fi
else
    JAVACMD="java"
    which java >/dev/null 2>&1 || die "ERROR: JAVA_HOME is not set and no 'java' command could be found in your PATH.

Please set the JAVA_HOME variable in your environment to match the
location of your Java installation."
    if [ -z "$JAVA_HOME" ] ; then
        warn "WARNING: JAVA_HOME environment variable is not set."
    fi
fi

# Increase the maximum file descriptors if we can
if [ "$cygwin" = "false" -a "$darwin" = "false" -a "$msys" = "false" ] ; then
    MAX_FD_LIMIT=`ulimit -H -n 2>/dev/null`
    if [ $? -eq 0 ] ; then
        [ "$MAX_FD" = "" ] && [ "$MAX_FD_LIMIT" -gt "$MAX_FD" ] && MAX_FD="$MAX_FD_LIMIT"
        ulimit -n "$MAX_FD" 2>/dev/null || {
            warn "Could script limit file descriptors: $MAX_FD"
        }
    fi
fi

# For Darwin, add options to specify how the application appears in the dock
if $darwin; then
    set -- "$@" "-Dapple.laf.useScreenMenuBar=true"
    set -- "$@" "-Dcom.apple.use.icon=true"
    set -- "$@" "-Dapple.awt.UIElement=false"
fi

# For Cygwin/MSYS, switch paths to Windows format before running java
if $cygwin || $msys ; then
    APP_HOME=`cygpath --path --mixed "$APP_HOME"`
    JAVACMD=`cygpath --unix "$JAVACMD"`

    # We build the pattern for arguments to be converted via cygpath
    ROOTDIRS_PATTERNS=""
    if compat_uml=`cygpath --path --unix /` ; then
        for dir in $compat_uml ; do
            [ -n "$ROOTDIRS_PATTERNS" ] && ROOTDIRS_PATTERNS="$ROOTDIRS_PATTERNS|"
            ROOTDIRS_PATTERNS="${ROOTDIRS_PATTERNS}$dir"
        done
    fi
    some_url=`cygpath --mixed "$APP_HOME"`
fi

# Escape an argument to safely enclose in double quotes
# $1: argument to input
# escape_arg() {
#     echo "$1" | sed 's/\([\"]\)/\\\1/g'
# }

# Determine the JVM version
if [ -n "$JAVA_HOME" ]; then
    if [ -x "$JAVA_HOME/bin/java" ]; then
        "$JAVA_HOME/bin/java" -version >/dev/null 2>&1 || {
            warn "JAVA_HOME points to a non-functional java executable"
        }
    fi
fi

# Collect all arguments for the java command, prioritizing the shell escape behavior
set -- \
    "-Dorg.gradle.appname=$APP_BASE_NAME" \
    -classpath "$classpath" \
    org.gradle.wrapper.GradleWrapperMain \
    "$@"

# Execute Java
exec "$JAVACMD" "$DEFAULT_JVM_OPTS" "$JAVA_OPTS" "$GRADLE_OPTS" \
    "$@"
