import { profileData } from "../data/profileData.js";

export const chatWithAgent = (req, res) => {
  const { message } = req.body;
  const msg = message.toLowerCase();

  let reply = "Ask me about Ashish’s skills, projects, goals, or coding journey 😊";

  if (msg.includes("who") || msg.includes("about"))
    reply = profileData.intro;

  else if (msg.includes("skill"))
    reply = profileData.skills;

  else if (msg.includes("project"))
    reply = profileData.projects;

  else if (msg.includes("leetcode") || msg.includes("dsa"))
    reply = profileData.leetcode;

  else if (msg.includes("goal") || msg.includes("future"))
    reply = profileData.goals;

  res.json({ reply });
};
