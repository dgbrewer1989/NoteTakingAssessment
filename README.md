# NoteTakingAssessment

This was a task to create a note taking backend application. 
The result is an application with a simple postgres backing table and an authentication route. 
No authorization was implemented yet. There are endpoints to authenticate, register, create a note, and retrieve all notes for a specific user.

Design choices I made:
- Using a simple authentication layer.
  - I could have used something more built into spring security but opted for the crypto approach. It's quick and easy to use. I would have preferred more work done there for security sake because I know I haven't tested every route but It was quick enough for the situation.
- JPA vs raw queries
  - I'm used to raw queries in most situations but given the time frame I had, I opted to just work out of JPA. This ended up being a challenging undertaking because JPA can be difficult to work with when changing requirements as you go. I ran into several issues as I wrote this application but that was purely because of designing as I was moving through this.


What I would change:
- I would have taken more time on tests. I wanted to use TDD for this application but ran into issues setting up spring security and the backing database, so I spent time there instead.
- I wasn't able to verify every aspect of the functionality on the note taking side and I wish I had more time to verify that.