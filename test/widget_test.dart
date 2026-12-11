import 'package:flutter_test/flutter_test.dart';
import 'package:juan_by_juan/core/configurations/flavors.dart';

void main() {
  TestWidgetsFlutterBinding.ensureInitialized();

  test('dev flavor loads its name from the env file', () async {
    await FlavorConfig.initialize(Flavor.dev);

    expect(FlavorConfig.instance.appName, 'Juan-by-Juan DEV');
    expect(FlavorConfig.instance.flavorName, 'DEV');
    expect(FlavorConfig.instance.isProduction, isFalse);
  });
}
