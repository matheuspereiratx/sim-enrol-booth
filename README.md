# SIM activation: guided enrolment

A guided capture screen that coaches the subscriber into a good enrolment photo before saving them.

Still being filled in. The roadmap below is what I intend to do next.

## Run it

1. `app/libs/` needs the FaceOnLive aar (plus the capture module for the guided screen); it comes from https://github.com/FaceOnLive/Face-Recognition-SDK-Android.
2. You need a licence key. The machine code comes from `FaceSdk.machineCode(context)`; put the key you get back in `local.properties` as `face.license`.
3. Android Studio Hedgehog or newer with JDK 17. Open the project and wait for the sync.
4. Run it on a real arm64 phone. The emulator camera is not good enough for liveness.
5. Tap *Start enrolment*, follow the oval, then fill in the name and the ID no. on the review panel.

## Before you use this for real

- [ ] Get consent and write down how long you keep each subscriber's face
- [ ] Measure the threshold on your own devices and lighting (the numbers here are a first guess)
- [ ] Provide a path for people the camera fails; a face check should never be the only way in
- [ ] Remove `allowBackup`-style leaks: check where the gallery and logs end up on the device
- [ ] Re-test after every SDK update, and pin the aar version you ship
- [ ] Agents are in shops with mixed lighting and shaky hands. Take the still on a tap instead of grabbing a moving frame.

## Credits

Uses the FaceOnLive Android SDK for detection, templates, liveness and the on-device gallery. SDK repo: https://github.com/FaceOnLive/Face-Recognition-SDK-Android

Want the document and the face checked together? That is what [idv-agent](https://github.com/faceonlive/idv-agent) is for.
