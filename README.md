# assignment2-playlist

Small Java OOP project for a music playlist core. It models artists, songs, and playlists using private fields and plain arrays. Artists stay immutable after creation, while songs track play and like counts. Playlists keep songs in order, allow sharing one song across lists, and reject bad input without crashing.

![Class diagram](docs/classes.png)

## Build and run

Compile from the project root:

javac -d out src/*.java

Run the demo and tests:

java -cp out Main
java -cp out LabTests

Screenshots:
- docs/screenshots/main.png
- docs/screenshots/tests.png

## Notes

getArtist() can return the Artist object directly because Artist has only final fields and no setters, so callers cannot break its state. getSongs() has to return a new array copy because arrays in Java are mutable; if it returned the internal field, outside code could put nulls or wipe entries inside the playlist.

Playlist and Song are an aggregation because a song exists on its own and can sit in more than one playlist at the same time. Deleting a playlist does not delete the song.

One bug I hit while writing Playlist was forgetting to shift elements left and clear the last slot in remove(), which left a duplicate reference at the end. Fixing the loop bounds and nulling songs[count - 1] solved it.

# AI use

Drafted initial structure and checked edge cases with an assistant; reviewed and edited the code by hand. Autocomplete in the IDE was off.