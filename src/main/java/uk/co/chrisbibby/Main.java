package uk.co.chrisbibby;

import picocli.CommandLine;
import picocli.CommandLine.Command;

import java.util.concurrent.Callable;

@Command(
    name = "simple-cli",
    mixinStandardHelpOptions = true,
    version = "simple-cli 1.0.0",
    description = "Example cli tool",
    subcommands = {
        Hello.class
    })
public class Main implements Callable<Integer> {
  public static void main(
      final String[] args
  ) {
    System.exit(new CommandLine(new Main()).execute(args));
  }

  @Override
  public Integer call() {
    CommandLine.usage(this, System.out);
    return 0;
  }
}