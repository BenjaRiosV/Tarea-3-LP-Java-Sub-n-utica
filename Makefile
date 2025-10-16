MAIN_CLASS = Main

SRC_DIR = .

PACKAGES_DIR = src

BIN_DIR = bin

SOURCES = $(shell find $(PACKAGES_DIR) -name "*.java") $(MAIN_CLASS).java

.PHONY: clean
clean:
	rm -rf $(BIN_DIR)/*

.PHONY: compile
compile: clean
	mkdir -p $(BIN_DIR)
	javac -sourcepath $(PACKAGES_DIR) -d $(BIN_DIR) $(SOURCES)

.PHONY: run
run: compile
	java -cp $(BIN_DIR) $(MAIN_CLASS)

.PHONY: all
all: run