const { users } = require("../data/fakeDatabase");

exports.login = (req, res) => {
  const { email, password } = req.body;

  const user = users.find(
    u => u.email === email && u.password === password
  );

  if (!user) {
    return res.status(401).json({ message: "Email ou senha inválidos" });
  }

  res.json({
    id: user.id,
    name: user.name,
    email: user.email
  });
};
